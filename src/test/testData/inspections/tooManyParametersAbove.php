<?php
// Threshold: 3 for functions — 4 params should trigger
function <warning descr="Function has 4 parameters (threshold: 3)">tooManyParams</warning>($a, $b, $c, $d): void
{
    echo $a . $b . $c . $d;
}

class Baz {
    // 5 params on a regular method should trigger
    public function <warning descr="Function has 5 parameters (threshold: 3)">bigMethod</warning>($a, $b, $c, $d, $e): void
    {
        echo $a;
    }
}
