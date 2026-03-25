<?php
// Expected cognitive complexity: 3
// if: +1 (nesting=0), ternary inside if: +1+1 (hybrid, nesting=1)
function hybridTernary($a, $b): int
{
    if ($a) {
        return $b ? 1 : 2;
    }
    return 0;
}