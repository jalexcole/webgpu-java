package org.webgpu.api.internal;

import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensible;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;

public sealed interface Chainable permits Extensionable, Extensible {
    
    default <T extends Extensionable & WGPUStruct> void addChainedStruct(ChainedStruct<T> chainedStruct) {
    }

    default Optional<ChainedStruct<? extends Extensionable>> getChainedStruct() {
        return Optional.empty();
    }
}
