<?php
// Threshold: 2 — depth 3 should trigger
function <warning descr="Nesting depth is 3 (threshold: 2)">deeplyNested</warning>($a, $b, $c): void
{
    if ($a) {
        if ($b) {
            if ($c) {
                echo 'deep';
            }
        }
    }
}

class Nested {
    public function <warning descr="Nesting depth is 3 (threshold: 2)">nestedMethod</warning>($items): void
    {
        foreach ($items as $item) {
            if ($item > 0) {
                for ($i = 0; $i < $item; $i++) {
                    echo $i;
                }
            }
        }
    }
}
