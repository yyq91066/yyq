<template>
  <div class="home">
    <div class="header">
      <h2>最新文章</h2>
      <router-link to="/create" class="create-link">创建文章</router-link>
    </div>
    <div v-if="loading">加载中...</div>
    <div v-else>
      <div v-for="post in posts" :key="post.id" class="post-item">
        <h3>
          <router-link :to="'/post/' + post.id">{{ post.title }}</router-link>
        </h3>
        <p>{{ post.content.substring(0, 100) }}...</p>
        <p class="author">作者: {{ post.author }}</p>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Home',
  data() {
    return {
      posts: [],
      loading: true
    }
  },
  mounted() {
    this.fetchPosts()
  },
  methods: {
    async fetchPosts() {
      try {
        const response = await axios.get('/api/posts')
        this.posts = response.data
        this.loading = false
      } catch (error) {
        console.error('获取文章列表失败:', error)
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.create-link {
  background-color: #333;
  color: white;
  padding: 0.5rem 1rem;
  text-decoration: none;
  border-radius: 4px;
}

.create-link:hover {
  background-color: #555;
}

.post-item {
  border-bottom: 1px solid #eee;
  padding: 1rem 0;
}

.post-item h3 a {
  text-decoration: none;
  color: #333;
}

.author {
  color: #666;
  font-size: 0.9rem;
}
</style>