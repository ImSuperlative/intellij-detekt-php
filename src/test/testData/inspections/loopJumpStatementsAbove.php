<?php
// Threshold: 1 — 2 jump statements should trigger
function loopWithTwoJumps(array $items): void
{
    <warning descr="Loop has 2 jump statements (max: 1)">foreach</warning> ($items as $item) {
        if ($item === null) {
            continue;
        }
        if ($item === 'done') {
            break;
        }
        echo $item;
    }
}

// Nested loop: inner loop triggers, outer does not
function nestedLoops(array $matrix): void
{
    foreach ($matrix as $row) {
        <warning descr="Loop has 2 jump statements (max: 1)">foreach</warning> ($row as $cell) {
            if ($cell === 0) {
                continue;
            }
            if ($cell < 0) {
                break;
            }
            echo $cell;
        }
    }
}
