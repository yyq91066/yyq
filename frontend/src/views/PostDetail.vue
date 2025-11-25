<template>
  <div class="post-detail" v-if="post">
    <h2>{{ post.title }}</h2>
    <p class="author">作者: {{ post.author }}</p>
    <div class="content">
      {{ post.content }}
    </div>
    <button @click="goBack">返回</button>
  </div>
  <div v-else>
    文章不存在或加载失败。
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'PostDetail',
  data() {
    return {
      post: null
    }
  },
  mounted() {
    const postId = this.$route.params.id
    this.fetchPost(postId)
  },
  methods: {
    async fetchPost(id) {
      try {
        const response = await axios.get(`/api/posts/${id}`)
        this.post = response.data
      } catch (error) {
        console.error('获取文章详情失败:', error)
      }
    },
    goBack() {
      this.$router.go(-1)
    }
  }
}
</script>

<style scoped>
.post-detail {
  padding: 1rem;
}

.author {
  color: #666;
  font-style: italic;
}

.content {
  margin: 1rem 0;
  line-height: 1.6;
}
</style>