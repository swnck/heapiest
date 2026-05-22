#include "com_swnck_heapiest_SimulateHeapOverflow.h"

#include <stdlib.h>
#include <string.h>
#include <stdio.h>

JNIEXPORT void JNICALL Java_com_swnck_heapiest_SimulateHeapOverflow_simulate
  (JNIEnv *env, jobject obj) {

    size_t size = 128 * 1024 * 256; // 128 KB

    char *buffer = malloc(size);

    if (buffer == NULL) {
        return;
    }

    printf("Allocated %zu bytes at %p\n", size, buffer);

    // heap buffer overflow
    for (int i = 0; i < 512; i++) {
        memset(buffer + size + i * 1024, 'a', 1024); // overflow by writing beyond the allocated buffer
    }
}