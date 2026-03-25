<?php
// Threshold: 1 — 1 jump statement, at threshold, no warning
function loopWithOneBreak(array $items): void
{
    foreach ($items as $item) {
        if ($item === 'done') {
            break;
        }
        echo $item;
    }
}

// No jump statements, no warning
function simpleLoop(array $items): void
{
    foreach ($items as $item) {
        echo $item;
    }
}

// 1 continue, at threshold, no warning
function loopWithOneContinue(array $items): void
{
    foreach ($items as $item) {
        if ($item === null) {
            continue;
        }
        echo $item;
    }
}
