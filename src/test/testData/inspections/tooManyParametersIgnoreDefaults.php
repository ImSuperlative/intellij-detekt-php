<?php
// With ignoreDefaultParameters=true and threshold=3
// Only non-default params count
function <warning descr="Function has 4 parameters (threshold: 3)">tooManyRequired</warning>($a, $b, $c, $d, $e = 'default'): void
{
    echo $a;
}

function fineWithDefaults($a, $b, $c = 1, $d = 2, $e = 3): void
{
    echo $a;
}
