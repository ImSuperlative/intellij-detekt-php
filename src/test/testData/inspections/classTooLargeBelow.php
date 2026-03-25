<?php
// Threshold: 8 — 4 total statements, no warning
class SmallClass {
    public function methodOne(): void
    {
        $a = 1;
        $b = 2;
    }

    public function methodTwo(): void
    {
        $c = 3;
        $d = 4;
    }
}

// Empty methods class, no warning
class EmptyClass {
    public function methodOne(): void {}
    public function methodTwo(): void {}
}
