<?php

// ⚠ Nesting depth is 5 (threshold: 3)
function importData(array $rows): void
{
    foreach ($rows as $row) { // depth 1
        if ($row['active']) { // depth 2
            try { // depth 3
                foreach ($row['items'] as $item) { // depth 4
                    if ($item['valid']) { // depth 5
                        // ...
                    }
                }
            } catch (\Exception $e) {
                // ...
            }
        }
    }
}
