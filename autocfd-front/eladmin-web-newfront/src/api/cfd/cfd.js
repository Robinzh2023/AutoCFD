import request from '@/utils/request'

export function addCFDTask(data) {
  return request({
    url: 'api/cfdTask',
    method: 'post',
    data
  })
}

export function get(params) {
  return request({
    url: 'api/cfdTask',
    method: 'get',
    params
  })
}

export function getThisMoment(taskId) {
  return request({
    url: 'api/cfdTaskImage/getLastImgByTaskId',
    method: 'get',
    params: {
      taskId: taskId
    }
  })
}

//获取所有图片
export function getImgs(id, imageType) {
  const params = {
    taskId: id,
    imageType: imageType
  }
  return request({
    url: 'api/cfdTaskImage',
    method: 'get',
    params
  })
}

export function getGif(taskId) {
  return request({
    url: '/api/cfdTaskImage/gengif',
    method: 'get',
    params: {
      taskId: taskId
    }
  })
}
//获取正在计算资源列表
export function getCFDTasking() {
  return request({
    url: 'api/cfdResource',
    method: 'get'
  })
}

//停止任务
export function stopTask(id) {
  return request({
    url: 'api/cfdTask/end',
    method: 'get',
    params: {
      taskId: id
    }
  })
}

//删除任务
export function deleteTask(id) {
  return request({
    url: 'api/cfdTask/delete',
    method: 'get',
    params: {
      taskId: id
    }
  })
}
export function del(id) {
  return request({
    url: 'api/cfdTask',
    method: 'delete',
    data: ids
  })
}
//获取所有图片
export function getPicture(id, page, size, imageType) {
  const params = {
    taskId: id,
    page: page,
    size: size,
    imageType: imageType
  }
  return request({
    url: 'api/cfdTaskImage',
    method: 'get',
    params
  })
}

//刷新数组
export function edit(data) {
  return request({
    url: 'api/cfdTask',
    method: 'put',
    data
  })
}

export function getServerNum(){
  return request({
    url: 'api/cfdResource/getResourceNum',
    method: 'get'
  })
}

export function getTaskInfo(){
  return request({
    url : 'api/cfdTask/getTaskInfo',
    method: 'get'
  })
}
