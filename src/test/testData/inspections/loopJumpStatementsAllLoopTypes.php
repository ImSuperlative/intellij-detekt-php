<?php
function allLoopTypes(): void
{
    <warning descr="Loop has 2 jump statements (max: 1)">for</warning> ($i = 0; $i < 10; $i++) {
        if ($i === 3) continue;
        if ($i === 7) break;
    }

    $x = 0;
    <warning descr="Loop has 2 jump statements (max: 1)">while</warning> ($x < 10) {
        if ($x === 3) { $x++; continue; }
        if ($x === 7) break;
        $x++;
    }

    $y = 0;
    <warning descr="Loop has 2 jump statements (max: 1)">do</warning> {
        if ($y === 3) { $y++; continue; }
        if ($y === 7) break;
        $y++;
    } while ($y < 10);
}
