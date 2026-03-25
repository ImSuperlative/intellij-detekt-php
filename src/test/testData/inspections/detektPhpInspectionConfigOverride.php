<?php
// Config overrides threshold to 1 — complexity 2 should trigger
function <warning descr="Cyclomatic complexity is 2 (threshold: 1)">simpleIf</warning>($a): void
{
    if ($a) {
        echo 'yes';
    }
}