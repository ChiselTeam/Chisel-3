package io.github.chiselteam.chisel.client.model;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static io.github.chiselteam.chisel.client.model.FuturaModel.Part.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FuturaModelTest {
    private static final BlockPos ORIGIN = BlockPos.ZERO;

    @Test
    void isolatedAndOneSidedConnectionsUseSingleTexture() {
        var single = new FuturaModel.Faces(SINGLE, SINGLE, SINGLE);
        assertEquals(single, FuturaModel.selectFaces(ORIGIN, p -> false));
        assertEquals(single, FuturaModel.selectFaces(ORIGIN, p -> p.equals(ORIGIN.east())));
    }

    @Test
    void pairedNeighborsSelectHorizontalOrVerticalByFaceAxis() {
        var x = Set.of(ORIGIN.east(), ORIGIN.west());
        var z = Set.of(ORIGIN.north(), ORIGIN.south());
        assertEquals(new FuturaModel.Faces(SINGLE, HORIZONTAL, HORIZONTAL), FuturaModel.selectFaces(ORIGIN, x::contains));
        assertEquals(new FuturaModel.Faces(HORIZONTAL, VERTICAL, SINGLE), FuturaModel.selectFaces(ORIGIN, z::contains));
    }

    @Test
    void centerNeedsAllEightNeighborsAndVerticalTakesPriority() {
        Set<BlockPos> plane = new HashSet<>(Set.of(ORIGIN.east(), ORIGIN.west(), ORIGIN.above(), ORIGIN.below()));
        assertEquals(VERTICAL, FuturaModel.selectFaces(ORIGIN, plane::contains).get(Direction.Axis.Z));
        plane.addAll(Set.of(ORIGIN.east().above(), ORIGIN.east().below(), ORIGIN.west().above(), ORIGIN.west().below()));
        assertEquals(CENTER, FuturaModel.selectFaces(ORIGIN, plane::contains).get(Direction.Axis.Z));
        plane.remove(ORIGIN.east().above());
        assertEquals(VERTICAL, FuturaModel.selectFaces(ORIGIN, plane::contains).get(Direction.Axis.Z));
    }
}
