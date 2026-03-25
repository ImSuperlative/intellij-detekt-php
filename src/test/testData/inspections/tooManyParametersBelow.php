<?php
// Threshold: 3 — 2 params, no warning
function fewParams($a, $b): void
{
    echo $a . $b;
}

// Threshold: 3 — 3 params, at threshold, no warning
function atThreshold($a, $b, $c): void
{
    echo $a . $b . $c;
}

// No params, no warning
function noParams(): void
{
    echo 'hello';
}
