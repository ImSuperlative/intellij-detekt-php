<?php
// Expected cyclomatic complexity: 1
// Nested closure's branches should not count
function outer(): void
{
    $fn = function () {
        if (true) {}
        if (false) {}
    };
}