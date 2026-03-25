<?php
// Expected max nesting depth: 0
function outer(): void
{
    $fn = function () {
        if (true) {
            if (false) {}
        }
    };
}