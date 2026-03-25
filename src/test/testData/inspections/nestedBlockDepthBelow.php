<?php
// Threshold: 2 — depth 1, no warning
function shallowFunction($a): void
{
    if ($a) {
        echo 'a';
    }
}

// Threshold: 2 — depth 2, at threshold, no warning
function atThreshold($a, $b): void
{
    if ($a) {
        if ($b) {
            echo 'ok';
        }
    }
}

// Flat function, no warning
function flatFunction(): void
{
    echo 'hello';
}

// Threshold: 2 — else-if does NOT add nesting depth, depth stays at 1
function elseIfFlat($a, $b, $c): void
{
    if ($a) {
        echo 'a';
    } elseif ($b) {
        echo 'b';
    } else {
        echo 'c';
    }
}
