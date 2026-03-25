<?php
// Threshold: 5
// Three flat ifs = 3, no warning
function flatBranches($a, $b, $c): void
{
    if ($a) {
        echo 'a';
    }
    if ($b) {
        echo 'b';
    }
    if ($c) {
        echo 'c';
    }
}

// Simple method, no warning
function simple(): void
{
    echo 'hello';
}
