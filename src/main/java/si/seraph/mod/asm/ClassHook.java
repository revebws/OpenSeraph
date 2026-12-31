package si.seraph.mod.asm;

import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.Grouping;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

import si.seraph.mod.platform.ClientType;

public abstract class ClassHook implements Opcodes {
   @NotNull
   private final Map<String, EnumSet<ClientType>> targets;

   public ClassHook(@NotNull Map<String, ? extends EnumSet<ClientType>> targets) {
      this.targets = (Map)targets;
   }

   @NotNull
   public final Map<String, EnumSet<ClientType>> getTargets() {
      return this.targets;
   }

   public ClassHook(@NotNull String... targets) {
      this(EnumSet.allOf(ClientType.class), Arrays.copyOf(targets, targets.length));
   }

   public ClassHook(@NotNull ClientType client, @NotNull String... targets) {
      this(EnumSet.of(client), Arrays.copyOf(targets, targets.length));
   }

   public ClassHook(@NotNull EnumSet<ClientType> clients, @NotNull String... targets) {
      this(sameClients(clients, targets));
   }

   private static Map<String, EnumSet<ClientType>> sameClients(EnumSet<ClientType> clients, String[] targets) {
      Map clientsByTarget = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(targets.length), 16));
      int i = 0;

      for (int j = targets.length; i < j; i++) {
         String target = targets[i];
         clientsByTarget.put(target, clients);
      }

      return clientsByTarget;
   }

   public ClassHook(@NotNull Pair<String, ? extends EnumSet<ClientType>>... pairs) {
      this(groupClientSets(pairs));
   }

   private static Map<String, EnumSet<ClientType>> groupClientSets(Pair<String, ? extends EnumSet<ClientType>>[] pairs) {
      Grouping grouping = new PairKeyGrouping(pairs);
      Grouping sourceGrouping = grouping;
      Map groups = new LinkedHashMap();
      Iterator iterator = grouping.sourceIterator();

      while (iterator.hasNext()) {
         Object element = iterator.next();
         Object key = sourceGrouping.keyOf(element);
         Object existing = groups.get(key);
         Object accumulator = existing == null && !groups.containsKey(key) ? EnumSet.noneOf(ClientType.class) : existing;
         Pair entry = (Pair)element;
         EnumSet enumSet = (EnumSet)accumulator;
         Collection clientSet = (Collection)entry.component2();
         enumSet.addAll(clientSet);
         groups.put(key, enumSet);
      }

      return groups;
   }

   public ClassHook(@NotNull Pair<String, ? extends ClientType>[] pairs, @NotNull Unit unused) {
      this(groupClients(pairs));
   }

   private static Map<String, EnumSet<ClientType>> groupClients(Pair<String, ? extends ClientType>[] pairs) {
      Grouping grouping = new PairKeyGrouping(pairs);
      Grouping sourceGrouping = grouping;
      Map groups = new LinkedHashMap();
      Iterator iterator = grouping.sourceIterator();

      while (iterator.hasNext()) {
         Object element = iterator.next();
         Object key = sourceGrouping.keyOf(element);
         Object existing = groups.get(key);
         Object accumulator = existing == null && !groups.containsKey(key) ? EnumSet.noneOf(ClientType.class) : existing;
         Pair entry = (Pair)element;
         EnumSet enumSet = (EnumSet)accumulator;
         ClientType clientType = (ClientType)entry.component2();
         enumSet.add(clientType);
         groups.put(key, enumSet);
      }

      return groups;
   }

   public ClassHook(Pair[] pairs, Unit unit, int mask, DefaultConstructorMarker defaultConstructorMarker) {
      this(pairs, ((mask & 2) != 0) ? Unit.INSTANCE : unit);
   }

   public abstract void transform(@NotNull ClassNode classNode, @NotNull ClientType client);

   @NotNull
   public FrameExpansion getFrameExpansion(@NotNull ClassReader cr, @NotNull ClientType client) {
      return FrameExpansion.Compressed;
   }

   @NotNull
   protected final String hookOwnerName() {
      return Type.getInternalName(this.getClass());
   }
}
