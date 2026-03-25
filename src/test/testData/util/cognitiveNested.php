<?php
// Expected cognitive complexity: 3
// if: +1 (nesting=0), inner if: +1+1 (nesting=1)
function nested($a, $b): void
{
    if ($a) {
        if ($b) {
            echo 'nested';
        }
    }
}