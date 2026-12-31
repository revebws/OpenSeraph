package si.seraph.mod.util;

import org.jetbrains.annotations.Nullable;

public final class ProtoField {
   private final int fieldNumber;
   private final int wireType;
   private final long varint;
   @Nullable
   private final byte[] bytes;

   public ProtoField(int fieldNumber, int wireType, long varint, @Nullable byte[] bytes) {
      this.fieldNumber = fieldNumber;
      this.wireType = wireType;
      this.varint = varint;
      this.bytes = bytes;
   }

   public final int getFieldNumber() {
      return this.fieldNumber;
   }

   public final int getWireType() {
      return this.wireType;
   }

   public final long getVarint() {
      return this.varint;
   }

   @Nullable
   public final byte[] getBs() {
      return this.bytes;
   }
}
