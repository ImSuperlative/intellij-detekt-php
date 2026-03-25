<?php
// Expected cognitive complexity: 3
// if: +1, elseif: +1 (structural), else: +1 (structural)
function structural($a, $b): void
{
    if ($a) {
        echo 'a';
    } elseif ($b) {
        echo 'b';
    } else {
        echo 'c';
    }
}