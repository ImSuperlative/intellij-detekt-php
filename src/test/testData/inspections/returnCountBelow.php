<?php
// Threshold: 2 — 1 return, no warning
function singleReturn(): string
{
    return 'hello';
}

// Threshold: 2 — 2 returns, at threshold, no warning
function twoReturns(bool $flag): string
{
    if ($flag) {
        return 'yes';
    }
    return 'no';
}

// No returns, no warning
function noReturn(): void
{
    echo 'hello';
}
