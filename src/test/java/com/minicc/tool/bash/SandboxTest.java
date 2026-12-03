package com.minicc.tool.bash;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Sandbox 的平台分支测试：Windows 不能再使用不存在的 /bin/sh。
 */
class SandboxTest {

    @Test
    void windowsUsesCmd() {
        assertEquals(List.of("cmd.exe", "/c", "echo hi"), Sandbox.shellArgv("echo hi", true));
    }

    @Test
    void unixUsesBinSh() {
        assertEquals(List.of("/bin/sh", "-c", "echo hi"), Sandbox.shellArgv("echo hi", false));
    }

    @Test
    void detectsWindowsOsNames() {
        assertTrue(Sandbox.isWindows("windows 11"));
        assertTrue(Sandbox.isWindows("windows 10"));
    }

    @Test
    void doesNotMistakeOtherSystemsForWindows() {
        assertFalse(Sandbox.isWindows("mac os x"));
        assertFalse(Sandbox.isWindows("linux"));
        assertFalse(Sandbox.isWindows("darwin")); // "darwin" 含子串 "win"
    }
}
