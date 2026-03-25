<?php
// Threshold: 3 — complexity 4 (base + if + && + ||)
function <warning descr="Cyclomatic complexity is 4 (threshold: 3)">logicalOps</warning>($a, $b, $c): void
{
    if ($a && $b || $c) {
        echo 'complex';
    }
}

// Threshold: 3 — complexity 2 (base + ternary), no warning
function simpleTernary($a): string
{
    return $a ? 'yes' : 'no';
}
