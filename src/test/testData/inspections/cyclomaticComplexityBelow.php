<?php
// Threshold: 3 — complexity 1 (base only), no warning
function simpleFunction(): void
{
    echo 'hello';
}

// Threshold: 3 — complexity 2 (base + 1 if), no warning
function oneIfFunction($a): void
{
    if ($a) {
        echo 'a';
    }
}

// Threshold: 3 — complexity 3 (base + 2 branches), at threshold, no warning
function atThreshold($a, $b): void
{
    if ($a) {
        echo 'a';
    } elseif ($b) {
        echo 'b';
    }
}
