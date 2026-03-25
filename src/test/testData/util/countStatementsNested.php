<?php
// Expected statement count: 3
// if counts as 1 statement, echo inside counts as 1, return counts as 1
function nested($a): int
{
    if ($a) {
        echo 'yes';
    }
    return 0;
}