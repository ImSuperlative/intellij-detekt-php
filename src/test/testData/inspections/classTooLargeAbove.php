<?php
// Threshold: 8 — 9 total statements across methods should trigger
class <warning descr="Class has 9 statements (threshold: 8)">LargeClass</warning> {
    public function methodOne(): void
    {
        $a = 1;
        $b = 2;
        $c = 3;
    }

    public function methodTwo(): void
    {
        $d = 4;
        $e = 5;
        $f = 6;
    }

    public function methodThree(): void
    {
        $g = 7;
        $h = 8;
        $i = 9;
    }
}
