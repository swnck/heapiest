package com.swnck.heapiest;

public class SimulateHeapOverflow {

    static {
        System.loadLibrary("native");
    }

    static void main() {
        new SimulateHeapOverflow().simulate();
    }

    private native void simulate();
}
