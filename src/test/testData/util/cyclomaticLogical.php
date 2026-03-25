<?php
// Expected cyclomatic complexity: 5
// base(1) + if(1) + &&(1) + ||(1) + ??(1)
function logicalOps($a, $b, $c): mixed
{
    if ($a && $b || $c) {
        return true;
    }

    return $a ?? $b;
}