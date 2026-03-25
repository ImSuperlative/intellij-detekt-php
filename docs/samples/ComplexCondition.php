<?php

function canAccess(User $user, Resource $resource): bool
{
    // ⚠ Condition has 4 logical operators (threshold: 3)
    if (
        $user->isActive()
        && $user->hasRole('admin') // +1
        || $user->isSuperAdmin() // +1
        && !$user->isBanned() // +1
        || $user->hasPermission('x') // +1
    ) {
        return true;
    }

    return false;
}
