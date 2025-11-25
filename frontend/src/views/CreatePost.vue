<template>
  <div class="create-post">
    <h2>创建新文章</h2>
    <form @submit.prevent="submitPost">
      <div class="form-group">
        <label for="title">标题:</label>
        <input type="text" id="title" v-model="post.title" required>
      </div>
      
      <div class="form-group">
        <label for="author">作者:</label>
        <input type="text" id="author" v-model="post.author" required>
      </div>
      
      <div class="form-group">
        <label for="content">内容:</label>
        <textarea id="content" v-model="post.content" rows="10" required></textarea>
      </div>
      
      <button type="submit">发布文章</button>
      <button type="button" @click="goBack">返回</button>
    </form>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'CreatePost',
  data() {
    return {
      post: {
        title: '',
        author: '',
        content: ''
      }
    }
  },
  methods: {
    async submitPost() {
      try {
        await axios.post('/api/posts', this.post)
        alert('文章发布成功!')
        this.$router.push('/')
      } catch (error) {
        console.error('发布文章失败:', error)
        alert('发布文章失败，请重试!')
      }
    },
    goBack() {
      this.$router.go(-1)
    }
  }
}
</script>

<style scoped>
.create-post {
  padding: 1rem;
}

.form-group {
  margin-bottom: 1rem;
}

label {
  display: block;
  margin-bottom: 0.5rem;
  font-weight: bold;
}

input, textarea {
  width: 100%;
  padding: 0.5rem;
  border: 1px solid #ccc;
  border-radius: 4px;
  box-sizing: border-box;
}

textarea {
  resize: vertical;
}

button {
  background-color: #333;
  color: white;
  padding: 0.5rem 1rem;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  margin-right: 0.5rem;
}

button:hover {
  background-color: #555;
}
</style>