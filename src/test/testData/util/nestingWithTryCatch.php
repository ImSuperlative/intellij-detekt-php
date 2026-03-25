<?php
// Expected max nesting depth: 2
function withTryCatch(): void
{
    try {
        if (true) {
            echo 'nested';
        }
    } catch (\Exception $e) {
        echo 'catch';
    }
}