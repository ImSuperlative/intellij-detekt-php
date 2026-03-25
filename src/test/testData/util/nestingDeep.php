<?php
// Expected max nesting depth: 3
function deep($a, $items): void
{
    if ($a) {
        foreach ($items as $item) {
            while (true) {
                break;
            }
        }
    }
}