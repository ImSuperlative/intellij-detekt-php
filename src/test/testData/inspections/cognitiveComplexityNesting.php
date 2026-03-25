<?php
// Threshold: 5
// if (+1) > if (+1 +1) > if (+1 +2) + else (+1) = 7
function <warning descr="Cognitive complexity is 7 (threshold: 5)">tripleNested</warning>($a, $b, $c): void
{
    if ($a) {
        if ($b) {
            if ($c) {
                echo 'deep';
            } else {
                echo 'not c';
            }
        }
    }
}

// if (+1) + elseif (+1) + else (+1) = 3, no warning
function flatIfElse($x): void
{
    if ($x > 0) {
        echo 'positive';
    } elseif ($x < 0) {
        echo 'negative';
    } else {
        echo 'zero';
    }
}
