<?php
// This file is excluded via config — no warnings expected
function complexButExcluded($a, $b, $c, $d): void
{
    if ($a) {
        echo 'a';
    } elseif ($b) {
        echo 'b';
    } elseif ($c) {
        echo 'c';
    } elseif ($d) {
        echo 'd';
    }
}