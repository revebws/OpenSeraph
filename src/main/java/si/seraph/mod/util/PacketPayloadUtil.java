package si.seraph.mod.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import kotlin.collections.ArraysKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PacketPayloadUtil {
   public static final int WIRE_VARINT = 0;
   public static final int WIRE_FIXED64 = 1;
   public static final int WIRE_LENGTH_DELIMITED = 2;
   public static final int WIRE_FIXED32 = 5;

   @Nullable
   public static final List<ProtoField> parseFields(@NotNull byte[] payload) {
      ArrayList fields = new ArrayList();
      int offset = 0;

      while (offset < payload.length) {
         VarintRead readTag = readVarint(payload, offset);
         if (readTag == null) {
            return null;
         }

         VarintRead tag = readTag;
         offset = tag.getNextOffset();
         int fieldNumber = (int)(tag.getDecoded() >>> 3);
         if (fieldNumber <= 0) {
            return null;
         }

         switch ((int)(tag.getDecoded() & 7L)) {
            case 0:
               readTag = readVarint(payload, offset);
               if (readTag == null) {
                  return null;
               }

               VarintRead varintRead = readTag;
               fields.add(new ProtoField(fieldNumber, 0, varintRead.getDecoded(), null));
               offset = varintRead.getNextOffset();
               break;
            case 1:
               if (offset + 8 > payload.length) {
                  return null;
               }

               fields.add(new ProtoField(fieldNumber, 1, readLittleEndian(payload, offset, 8), null));
               offset += 8;
               break;
            case 2:
               readTag = readVarint(payload, offset);
               if (readTag == null) {
                  return null;
               }

               VarintRead lengthRead = readTag;
               if (lengthRead.getDecoded() >= 0L && lengthRead.getDecoded() <= payload.length - lengthRead.getNextOffset()) {
                  int endOffset = lengthRead.getNextOffset() + (int)lengthRead.getDecoded();
                  fields.add(new ProtoField(fieldNumber, 2, lengthRead.getDecoded(), ArraysKt.copyOfRange(payload, lengthRead.getNextOffset(), endOffset)));
                  offset = endOffset;
                  break;
               }

               return null;
            case 3:
            case 4:
            default:
               return null;
            case 5:
               if (offset + 4 > payload.length) {
                  return null;
               }

               fields.add(new ProtoField(fieldNumber, 5, readLittleEndian(payload, offset, 4), null));
               offset += 4;
         }
      }

      return fields;
   }

   @Nullable
   public static final Long getLastVarint(@NotNull List<ProtoField> receiver, int fieldNumber) {
      ListIterator listIterator = receiver.listIterator(receiver.size());

      Object matched;
      while (true) {
         if (!listIterator.hasPrevious()) {
            matched = null;
            break;
         }

         Object candidate = listIterator.previous();
         ProtoField protoField = (ProtoField)candidate;
         if (protoField.getFieldNumber() == fieldNumber && protoField.getWireType() == 0) {
            matched = candidate;
            break;
         }
      }

      return (ProtoField)matched != null ? ((ProtoField)matched).getVarint() : null;
   }

   @Nullable
   public static final byte[] getLastBytes(@NotNull List<ProtoField> receiver, int fieldNumber) {
      ListIterator listIterator = receiver.listIterator(receiver.size());

      Object matched;
      while (true) {
         if (!listIterator.hasPrevious()) {
            matched = null;
            break;
         }

         Object candidate = listIterator.previous();
         ProtoField protoField = (ProtoField)candidate;
         if (protoField.getFieldNumber() == fieldNumber && protoField.getWireType() == 2) {
            matched = candidate;
            break;
         }
      }

      return (ProtoField)matched != null ? ((ProtoField)matched).getBs() : null;
   }

   @Nullable
   public static final String getLastString(@NotNull List<ProtoField> receiver, int fieldNumber) {
      byte[] found = getLastBytes(receiver, fieldNumber);
      String decoded;
      if (found != null) {
         byte[] foundBytes = found;
         Charset charset = StandardCharsets.UTF_8;
         decoded = new String(foundBytes, charset);
      } else {
         decoded = null;
      }

      return decoded;
   }

   @NotNull
   public static final List<byte[]> getAllBytes(@NotNull List<ProtoField> receiver, int fieldNumber) {
      Iterable iterable = receiver;
      ArrayList matches = new ArrayList();

      for (Object element : iterable) {
         ProtoField protoField = (ProtoField)element;
         byte[] found = protoField.getFieldNumber() == fieldNumber && protoField.getWireType() == 2 ? protoField.getBs() : null;
         if (found != null) {
            byte[] foundBytes = found;
            matches.add(foundBytes);
         }
      }

      return matches;
   }

   private static final VarintRead readVarint(byte[] payload, int offset) {
      long accumulated = 0L;
      byte shift = 0;

      for (int position = offset; position < payload.length; shift += 7) {
         if (shift > 63) {
            return null;
         }

         byte currentByte = payload[position];
         accumulated |= (currentByte & 127L) << shift;
         position++;
         if ((currentByte & 128) == 0) {
            return new VarintRead(accumulated, position);
         }
      }

      return null;
   }

   private static final long readLittleEndian(byte[] payload, int offset, int length) {
      long accumulated = 0L;

      for (int byteIndex = length - 1; -1 < byteIndex; byteIndex--) {
         accumulated = accumulated << 8 | payload[offset + byteIndex] & 255L;
      }

      return accumulated;
   }
}
