import request from '@/utils/request';

export function add(data) {
  return request({
    url: 'api/serverDeploy',
    method: 'post',
    // headers: {
    //   'Content-Type': 'x-www-form-urlencoded;charset=utf-8'
    // },
    data,
  });
}

// export function refresh(data) {
//   return request({
//     url: 'api/serverDeploy/refresh',
//     method: 'post',
//     data
//   })
// }

export function del(ids) {
  return request({
    url: 'api/serverDeploy',
    method: 'delete',
    data: ids,
  });
}

export function edit(data) {
  return request({
    url: 'api/serverDeploy',
    method: 'put',
    data,
  });
}

export function get() {
  return request({
    url: 'api/serverDeploy',
    method: 'get',
  });
}

export function getAll() {
  return request({
    url: 'api/serverDeploy/all',
    method: 'get',
  });
}

export default { add, edit, del, get, getAll };
