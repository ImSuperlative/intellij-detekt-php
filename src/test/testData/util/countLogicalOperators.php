<?php
// Expected logical operator count in condition: 3
// $a && $b || $c and $d
function withLogicalOps($a, $b, $c, $d): void
{
    if ($a && $b || $c and $d) {
        echo 'yes';
    }
}