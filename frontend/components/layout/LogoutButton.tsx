"use client";

import { useAuth } from "@/hooks/useAuth";
import { useRouter } from "next/navigation";


// Function component: renders the logout button
export function LogoutButton() {
    const router = useRouter();
    const { logout } = useAuth();

    // Function: signs the customer out
    async function handleLogout() {
        await logout();
        router.replace("/login");
        router.refresh();
    }

    return (
        <button type="button" onClick={handleLogout}>
            Logout
        </button>
    );
}