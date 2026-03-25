<?php
// Threshold: 5 — 3 statements, no warning
function shortFunction(): void
{
    $a = 1;
    $b = 2;
    echo $a + $b;
}

// Threshold: 5 — 5 statements, at threshold, no warning
function atThreshold(): void
{
    $a = 1;
    $b = 2;
    $c = 3;
    $d = 4;
    $e = 5;
}

// Empty function, no warning
function emptyFunction(): void
{
}
