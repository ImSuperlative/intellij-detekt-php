<?php
// Expected cognitive complexity: 3
// if: +1, &&: +1, ||: +1
function logicalOps($a, $b, $c): void
{
    if ($a && $b || $c) {
        echo 'yes';
    }
}