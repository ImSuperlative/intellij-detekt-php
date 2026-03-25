<?php

function processItems(array $items): void
{
    // ⚠ Loop has 3 jump statements (max: 1)
    foreach ($items as $item) {
        if ($item === null) {
            continue; // 1
        }
        if ($item->isSkipped()) {
            continue; // 2
        }
        if ($item->isLast()) {
            break; // 3
        }
        // ...
    }
}
