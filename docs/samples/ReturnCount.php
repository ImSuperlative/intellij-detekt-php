<?php

// ⚠ Function has 6 return statements (max: 3)
function classify(mixed $value): string
{
    if ($value === null) {
        return 'null'; // 1
    }
    if (is_bool($value)) {
        return 'boolean'; // 2
    }
    if (is_int($value)) {
        return 'integer'; // 3
    }
    if (is_float($value)) {
        return 'float'; // 4
    }
    if (is_string($value)) {
        return 'string'; // 5
    }
    return 'unknown'; // 6
}
