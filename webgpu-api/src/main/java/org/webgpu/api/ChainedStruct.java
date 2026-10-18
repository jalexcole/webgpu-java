package org.webgpu.api;

import java.util.Optional;
import org.webgpu.api.WGPUStruct;

public final class ChainedStruct<T extends Extensionable & WGPUStruct> {
    private final SType sType;
    private final T struct;

    public ChainedStruct(T struct, SType sType) {
        this.struct = struct;
        this.sType = sType;
    }

    public SType sType() {
        return sType;
    }

    public Optional<ChainedStruct<? extends Extensionable>> nextInChain() {
        return Optional.empty();
    }

    public T struct() {
        return struct;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((sType == null) ? 0 : sType.hashCode());
        result = prime * result + ((struct == null) ? 0 : struct.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof ChainedStruct))
            return false;
        ChainedStruct other = (ChainedStruct) obj;
        if (sType != other.sType)
            return false;
        if (struct == null) {
            if (other.struct != null)
                return false;
        } else if (!struct.equals(other.struct))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "ChainedStruct [sType()=" + sType()
                + ", nextInChain()=" + nextInChain()
                + ", struct()=" + struct()
                + "]";
    }

}
