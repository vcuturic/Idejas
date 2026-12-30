import { useState } from 'react'
import './App.css'
import PostEditor from './components/posts/PostEditor/PostEditor';
import PostList from './components/posts/PostList';
import ThemeToggle from './theme/ThemeToggle';

function App() {
    // Changing the key remounts the list, which reloads the posts.
    const [listKey, setListKey] = useState(0)

    return (
         <main>
            <div className="app-toolbar">
                <ThemeToggle />
            </div>
            <PostEditor onPublished={() => setListKey(key => key + 1)} />
            <PostList key={listKey} />
        </main>
    );
}

export default App
