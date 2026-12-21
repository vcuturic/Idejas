import './App.css'
import PostEditor from './components/posts/PostEditor/PostEditor';
import PostList from './components/posts/PostList';

function App() {
    return (
         <main>
            <PostEditor />
            <hr />
            <PostList />
        </main>
    );
}

export default App
