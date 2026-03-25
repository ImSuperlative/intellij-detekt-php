<?php
// Threshold: 1 — 1 throw, at threshold, no warning
function singleThrow(int $x): void
{
    if ($x < 0) {
        throw new \InvalidArgumentException('Must be positive');
    }
    echo $x;
}

// No throws, no warning
function noThrows(): void
{
    echo 'safe';
}
