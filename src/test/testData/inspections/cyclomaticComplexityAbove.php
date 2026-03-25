<?php
// Threshold: 3 — complexity 4 should trigger (base 1 + 3 branches)
function <warning descr="Cyclomatic complexity is 4 (threshold: 3)">complexFunction</warning>($a, $b, $c): void
{
    if ($a) {
        echo 'a';
    } elseif ($b) {
        echo 'b';
    } elseif ($c) {
        echo 'c';
    }
}

class Foo {
    public function <warning descr="Cyclomatic complexity is 5 (threshold: 3)">complexMethod</warning>($x): int
    {
        if ($x > 0) {
            return 1;
        } elseif ($x < 0) {
            return -1;
        }

        for ($i = 0; $i < 10; $i++) {
            if ($i === 5) {
                return 5;
            }
        }

        return 0;
    }
}
