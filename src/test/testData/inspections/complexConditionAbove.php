<?php
// Threshold: 2 — 3 logical operators should trigger
function complexConditions($a, $b, $c, $d): void
{
    if (<warning descr="Condition has 3 logical operators (threshold: 2)">$a && $b || $c && $d</warning>) {
        echo 'complex';
    }
}

class ConditionClass {
    public function check($x, $y, $z, $w): void
    {
        while (<warning descr="Condition has 3 logical operators (threshold: 2)">$x || $y || $z || $w</warning>) {
            break;
        }
    }
}
