<?php
// Threshold: 5 — 6 statements should trigger
function <warning descr="Method has 6 statements (threshold: 5)">longFunction</warning>(): void
{
    $a = 1;
    $b = 2;
    $c = 3;
    $d = 4;
    $e = 5;
    $f = 6;
}

class Bar {
    public function <warning descr="Method has 7 statements (threshold: 5)">longMethod</warning>(): void
    {
        $a = 1;
        $b = 2;
        $c = 3;
        $d = 4;
        $e = 5;
        echo $a;
        echo $b;
    }
}
