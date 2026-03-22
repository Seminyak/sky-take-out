import request from '@/utils/request'

// 获取板块列表
export function listBoards(query) {
  return request({
    url: '/portal/forum/boards',
    method: 'get',
    params: query
  })
}

// 获取板块详情
export function getBoardDetail(id) {
  return request({
    url: '/portal/forum/boards/' + id,
    method: 'get'
  })
}

// 获取帖子列表
export function listPosts(query) {
  return request({
    url: '/portal/forum/posts',
    method: 'get',
    params: query
  })
}

// 获取热门帖子
export function getHotPosts(limit) {
  return request({
    url: '/portal/forum/posts/hot',
    method: 'get',
    params: { limit }
  })
}

// 获取帖子详情
export function getPostDetail(id) {
  return request({
    url: '/portal/forum/posts/' + id,
    method: 'get'
  })
}

// 发布帖子
export function publishPost(data) {
  return request({
    url: '/portal/forum/posts',
    method: 'post',
    data: data
  })
}

// 点赞帖子
export function likePost(id) {
  return request({
    url: '/portal/forum/posts/' + id + '/like',
    method: 'put'
  })
}

// 获取我的帖子
export function getMyPosts(query) {
  return request({
    url: '/portal/forum/posts/my',
    method: 'get',
    params: query
  })
}

// 获取回复列表
export function listReplies(postId) {
  return request({
    url: '/portal/forum/posts/' + postId + '/replies',
    method: 'get'
  })
}

// 发表回复
export function publishReply(data) {
  return request({
    url: '/portal/forum/replies',
    method: 'post',
    data: data
  })
}

// 点赞回复
export function likeReply(id) {
  return request({
    url: '/portal/forum/replies/' + id + '/like',
    method: 'put'
  })
}
