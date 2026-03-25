<?php
// Threshold: 2 — 1 logical operator, no warning
function simpleCondition($a, $b): void
{
    if ($a && $b) {
        echo 'ok';
    }
}

// Threshold: 2 — 2 logical operators, at threshold, no warning
function atThreshold($a, $b, $c): void
{
    if ($a && $b || $c) {
        echo 'ok';
    }
}

// No logical operators, no warning
function noLogical($a): void
{
    if ($a) {
        echo 'ok';
    }
}
