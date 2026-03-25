<?php
// CyclomaticComplexity is set inactive in config — no warnings expected
function complexButInactive($a, $b, $c, $d): void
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