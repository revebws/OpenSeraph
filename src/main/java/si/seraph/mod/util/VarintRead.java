package si.seraph.mod.util;

final class VarintRead {
   private final long decoded;
   private final int nextOffset;

   public VarintRead(long decoded, int nextOffset) {
      this.decoded = decoded;
      this.nextOffset = nextOffset;
   }

   public final long getDecoded() {
      return this.decoded;
   }

   public final int getNextOffset() {
      return this.nextOffset;
   }
}
