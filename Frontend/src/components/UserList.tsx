import { useEffect, useState } from "react";
import { getUsers } from "../services/userService";
import type { User } from "../models/User";

function UserList() {
    const [users, setUsers] = useState<User[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        getUsers()
            .then(setUsers)
            .catch(() => setError("Failed to load users."))
            .finally(() => setLoading(false));
    }, []);

    if (loading) return <p>Loading users...</p>;
    if (error) return <p>{error}</p>;

    return (
        <div>
            <h2>Users</h2>

            {users.map(user => (
                <div key={user.id}>
                    <strong>{user.username}</strong>
                    <p>{user.displayName ?? "No display name"}</p>
                </div>
            ))}
        </div>
    );
}

export default UserList;